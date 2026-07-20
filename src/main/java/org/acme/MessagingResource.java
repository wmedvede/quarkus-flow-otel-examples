package org.acme;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.cloudevents.CloudEvent;
import io.cloudevents.core.builder.CloudEventBuilder;
import io.cloudevents.core.provider.EventFormatProvider;
import io.cloudevents.jackson.JsonCloudEventData;
import io.cloudevents.jackson.JsonFormat;
import jakarta.inject.Inject;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;
import org.eclipse.microprofile.reactive.messaging.Incoming;

import java.net.URI;
import java.util.UUID;

@Path("/messaging")
public class MessagingResource {

    private static final JsonFormat CE_JSON = (JsonFormat) EventFormatProvider.getInstance()
            .resolveFormat(JsonFormat.CONTENT_TYPE);

    @Inject
    ObjectMapper objectMapper;

    // Chanel to send events to the Flows Engine, sends events through `flow-in` topic
    @Inject
    @Channel("flow-in-outgoing")
    Emitter<byte[]> flowIn;


    @PUT
    @Path("/send")
    public Response sendMessage(JsonNode message) throws JsonProcessingException {
        String type = message.get("type").asText();
        JsonNode data = message.get("data");

        CloudEvent ce = CloudEventBuilder.v1().withId(UUID.randomUUID().toString())
                .withSource(URI.create("api:/workflow-messaging"))
                .withType(type)
                .withDataContentType("application/json")
                .withData(JsonCloudEventData.wrap(data))
                .build();

        byte[] ceBytes = CE_JSON.serialize(ce);
        flowIn.send(ceBytes);
        return Response.accepted().build();
    }

    @Incoming("flow-out-incoming")
    public void onFlowOut(byte[] record) {
        try {
            CloudEvent ce = CE_JSON.deserialize(record);
            if (ce == null || ce.getType() == null)
                return;

            ObjectMapper mapper = new ObjectMapper();
            mapper.registerModule(JsonFormat.getCloudEventJacksonModule());

            String json = mapper.writeValueAsString(ce);

            System.out.println("Event received: " + json);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
