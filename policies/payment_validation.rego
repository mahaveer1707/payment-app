package payment.validation

import rego.v1

default allow := false

allow if {
    input.service == "payment-app"
    input.operation == "validate_payment"
}