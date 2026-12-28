
package payment_app;

import account_app.grpc.AccountServiceGrpc;
import account_app.grpc.BalanceRequest;
import account_app.grpc.BalanceResponse;
import account_app.grpc.AccountValidationRequest;
import account_app.grpc.AccountValidationResponse;

import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.grpc.client.GrpcChannelFactory;

@Component
public class AccountGrpcClient {

    private final AccountServiceGrpc.AccountServiceBlockingStub stub;

    public AccountGrpcClient(GrpcChannelFactory channels) {
        this.stub = AccountServiceGrpc.newBlockingStub(
                channels.createChannel("localhost:9090"));
    }

    public BalanceResponse getBalance(String accountId) {
        BalanceRequest request = BalanceRequest.newBuilder()
                .setAccountId(accountId)
                .build();

        return stub.getBalance(request);
    }

    public AccountValidationResponse validateAccount(String accountId) {
        AccountValidationRequest request =
                AccountValidationRequest.newBuilder()
                        .setAccountId(accountId)
                        .build();

        return stub.validateAccount(request);
    }
}
