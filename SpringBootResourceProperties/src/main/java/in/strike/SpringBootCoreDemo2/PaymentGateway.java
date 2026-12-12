package in.strike.SpringBootCoreDemo2;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class PaymentGateway {

    private PaymentProperties paymentProperties;

//    @Value("${payment-property.type:Razor}")
//    private String type;
//    @Value("${payment-property.retry-count:3}")
//    private int retryCount;
//

//    public PaymentGateway(@Value("${payment-property.type}") String type, @Value("${payment-property.retry-count}") retryCount){
//        this.type = type;
//        this.retryCount = retryCount;
//    }

    public PaymentGateway(PaymentProperties paymentProperties){
        this.paymentProperties = paymentProperties;
    }

    public int getRetryCount() {
        return paymentProperties.getRetryCount();
    }

    public String getType() {
        return paymentProperties.getType();
    }

    public int getTimeout() {
        return paymentProperties.getTimeout();
    }

    public boolean isEnabled() {
        return paymentProperties.isEnabled();
    }

    public void run(){
        System.out.println(getRetryCount());
        System.out.println(getType());
        System.out.println(isEnabled());
        System.out.println(getTimeout());
    }

}
