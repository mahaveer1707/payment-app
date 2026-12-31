package payment.access

import rego.v1

default allow := false

allow if {
    input.service == "payment-app"
    input.operation == "initiate_payment"
}

allow if {
    input.service == "payment-app"
    input.operation == "get_payment"
}
