package config;

import com.cognitech.springintegration.Constants;
import com.cognitech.springintegration.model.Address;
import com.cognitech.springintegration.model.Student;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.annotation.IntegrationComponentScan;
import org.springframework.integration.annotation.ServiceActivator;
import org.springframework.integration.annotation.Transformer;
import org.springframework.integration.channel.DirectChannel;
import org.springframework.integration.config.EnableIntegration;
import org.springframework.integration.json.JsonToObjectTransformer;
import org.springframework.integration.json.ObjectToJsonTransformer;
import org.springframework.integration.router.HeaderValueRouter;
import org.springframework.integration.router.PayloadTypeRouter;
import org.springframework.integration.router.RecipientListRouter;
import org.springframework.integration.support.json.Jackson2JsonObjectMapper;
import org.springframework.messaging.MessageChannel;

@Configuration
@EnableIntegration
@IntegrationComponentScan
public class IntegrationConfig
{
    @Bean
    public MessageChannel receiverChannel()
    {
        return new DirectChannel();
    }

    //----------------------------------------------------------------------------------------------------------
    @Bean
    public MessageChannel replyChannel()
    {
        return new DirectChannel();
    }

    //----------------------------------------------------------------------------------------------------------
//    @Bean
//    @Transformer(inputChannel = Constants.GATEWAY_CHANNEL, outputChannel = Constants.STUDENT_JSON_OBJECT_CHANNEL)
//    public HeaderEnricher enrichHeaders()
//    {
//        return new HeaderEnricher(new HashMap<>());
//    }

    //----------------------------------------------------------------------------------------------------------
    @Bean
    @Transformer(inputChannel = Constants.STUDENT_CHANNEL, outputChannel = Constants.STUDENT_OBJECT_JSON_CHANNEL)
    public ObjectToJsonTransformer objectToJsonTransformer()
    {
        return new ObjectToJsonTransformer(getMapper());
    }

    //----------------------------------------------------------------------------------------------------------
    @Bean
    public Jackson2JsonObjectMapper getMapper()
    {
        ObjectMapper mapper = new ObjectMapper();
        return new Jackson2JsonObjectMapper(mapper);
    }

    //----------------------------------------------------------------------------------------------------------
    @Bean
    @Transformer(inputChannel = Constants.STUDENT_JSON_OBJECT_CHANNEL, outputChannel = Constants.STUDENT_JSON_OBJECT_FROM_TRANSFORMER_CHANNEL)
    public JsonToObjectTransformer jsonToObjectTransformer()
    {
        return new JsonToObjectTransformer(Student.class);
    }

    //----------------------------------------------------------------------------------------------------------
    /**
     * Create router depending on type of Object/Class to process
     * @return
     */
    @Bean
    @ServiceActivator(inputChannel = Constants.ROUTER_CHANNEL)
    public PayloadTypeRouter getPayloadRouter()
    {
        PayloadTypeRouter router = new PayloadTypeRouter();
        router.setChannelMapping(Student.class.getName(), Constants.STUDENT_ROUTER_CHANNEL);
        router.setChannelMapping(Address.class.getName(), Constants.ADDRESS_ROUTER_CHANNEL);
        return router;
    }

    //----------------------------------------------------------------------------------------------------------
    /**
     * Create broadcast router - simultaneously
     * @return
     */
    @Bean
    @ServiceActivator(inputChannel = Constants.ROUTER_CHANNEL)
    public RecipientListRouter getRecipientListRouter()
    {
        RecipientListRouter router = new RecipientListRouter();
        router.addRecipient("student.channel.1");
        router.addRecipient("student.channel.2");
        return router;
    }

    //----------------------------------------------------------------------------------------------------------
    /**
     * Create router based on Header value
     * @return
     */
    @Bean
    @ServiceActivator(inputChannel = Constants.ROUTER_CHANNEL)
    public HeaderValueRouter getHeaderValueRouter()
    {
        HeaderValueRouter router = new HeaderValueRouter("testHeaderName");
        //--- Value of testHeader used as key for channel mapping
        router.setChannelMapping("student", Constants.STUDENT_ROUTER_CHANNEL);
        router.setChannelMapping("address", Constants.ADDRESS_ROUTER_CHANNEL);
        return router;
    }
}
