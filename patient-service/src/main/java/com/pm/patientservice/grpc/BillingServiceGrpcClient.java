package com.pm.patientservice.grpc;


import billing.BillingRequest;
import billing.BillingResponse;
import billing.BillingServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class BillingServiceGrpcClient {
    private ManagedChannel channel;
    private static final Logger log = LoggerFactory.getLogger(BillingServiceGrpcClient.class);

  private final BillingServiceGrpc.BillingServiceBlockingStub blockingStub;



  public BillingServiceGrpcClient(
          @Value("${billing.service.address:localhost}") String serverAddress,
          @Value("${billing.service.grpc.port:9001}") int serverPort
  ){
      log.info("Connecting to Billing GRPC Service started at {}:{}",serverPort,serverAddress);
      channel = ManagedChannelBuilder.forAddress(serverAddress,
              serverPort).usePlaintext().build();
      blockingStub = BillingServiceGrpc.newBlockingStub(channel);
      System.out.println("gRPC state = " + channel.getState(true));
  }


    public BillingResponse createBillingAccount(String patientId, String name,
                                                String email) {
        log.info("Entering gRPC call to billing service");

        BillingRequest request = BillingRequest.newBuilder().setPatientId(patientId)
                .setName(name).setEmail(email).build();

        BillingResponse response = blockingStub.createBillingAccount(request);
        log.info("Received response from billing service via GRPC: {}", response);
        return response;
    }

}
