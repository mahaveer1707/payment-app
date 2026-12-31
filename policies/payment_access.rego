package payment.access

import rego.v1

default allow := false

allow if {
    input.service == "payment-app-V1"
    input.operation == "initiate_payment"
}

allow if {
    input.service == "payment-app-V2"
    input.operation == "get_payment"
}
