//package com.because.payment.config;
//
//import io.micrometer.context.ContextExecutorService;
//import io.micrometer.context.ContextRegistry;
//import io.micrometer.context.ThreadLocalAccessor;
//import io.micrometer.tracing.contextpropagation.SpanThreadLocalAccessor;
//import jakarta.annotation.PostConstruct;
//import org.springframework.context.annotation.Configuration;
//
//@Configuration
//public class TracingMdcBridgeConfig {
//
//    @PostConstruct
//    public void registerAccessors() {
//        // Đăng ký accessor cho Brave + MDC
//        ContextRegistry.getInstance().registerThreadLocalAccessor(new SpanThreadLocalAccessor());
//    }
//}
