package de.ostfale.qk;

import io.quarkiverse.resteasy.problem.HttpProblem;
import jakarta.ws.rs.core.Response;

/**
 * A Problem is a structured error. It’s closely related to exceptions: in fact, you’ll usually transform one into the other.
 * Using HttpProblem gives us a Problem implementation that already extends RuntimeException. That means we can throw it directly from resource methods.
 *  + withHeader adds an HTTP header alongside the JSON payload
 *  + .with("hello", "world") demonstrates a custom field. RFC 9457 explicitly allows extension members like this
 */
public class OutOfStockProblem extends HttpProblem {
    OutOfStockProblem(String message) {
        super(builder()
                .withTitle("Bad hello request")
                .withStatus(Response.Status.BAD_REQUEST)
                .withDetail(message)
                .withHeader("X-RFC7807-Message", message)
                .with("hello", "world"));
    }
}
