# Quarkus and RFC 9457: Smarter Error Handling for Modern APIs

-> https://www.the-main-thread.com/p/quarkus-rfc9457-api-error-handling <br>
-> https://github.com/quarkiverse/quarkus-resteasy-problem


Go beyond vague 400s and 500s and learn how to implement structured, standards-based error responses in your Quarkus applications with just a few lines of code.
You might remember RFC 7807, which standardized a machine-readable format for error responses in HTTP APIs. RFC 9457 is the successor to RFC 7807, and it's fully 
backward-compatible. The new spec encourages specific problem types and introduces a registry of common error categories. This avoids the usual flood of generic 400 and 500 
responses, and gives clients more context to handle errors intelligently.
