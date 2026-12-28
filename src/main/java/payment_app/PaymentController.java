
package payment_app;

import account_app.grpc.BalanceResponse;
import account_app.grpc.AccountValidationResponse;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;

import java.util.Map;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final RestClient restClient;
    private final AccountGrpcClient accountGrpcClient;

    public PaymentController(
            @Value("${account.service.url}") String accountUrl,
            AccountGrpcClient accountGrpcClient) {

        this.restClient = RestClient.builder()
                .baseUrl(accountUrl)
                .build();

        this.accountGrpcClient = accountGrpcClient;
    }

    // Existing REST call
    @GetMapping("/account/{id}")
    public Map getAccount(@PathVariable String id) {
        return restClient.get()
                .uri("/accounts/{id}", id)
                .retrieve()
                .body(Map.class);
    }

    // Existing REST call
    @PostMapping("/validate-account")
    public Map validateAccount(@RequestBody Map<String, String> request) {
        return restClient.post()
                .uri("/accounts/validate")
                .body(request)
                .retrieve()
                .body(Map.class);
    }

    // New gRPC call: getBalance
    @GetMapping("/grpc/balance/{id}")
    public Map<String, Object> getBalance(@PathVariable String id) {

    	BalanceResponse response = accountGrpcClient.getBalance(id);

    	return Map.of(
            "accountId", response.getAccountId(),
            "balance", response.getBalance(),
            "currency", response.getCurrency()
    );
    }

    // New gRPC call: validate
    @GetMapping("/grpc/validate-account/{id}")
    public Map<String, Object> validateAccountGrpc(
        @PathVariable String id) {

    AccountValidationResponse response =
            accountGrpcClient.validateAccount(id);

    return Map.of(
            "accountId", response.getAccountId(),
            "valid", response.getValid(),
            "message", response.getMessage()
    );
}
}
