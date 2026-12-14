## CDN
- https://medium.com/high-level-system-desgin-interview-prep/high-level-system-design-day-10-cdn-part-1-fd28b3363b0f

- https://medium.com/globant/content-delivery-networks-explained-part-2-23512ce5dcb1


## Cache-Control Header in http:

- https://www.cloudflare.com/learning/cdn/glossary/what-is-cache-control/

##  HEAD METHOD

- https://reqbin.com/Article/HttpHead

## Web api vs web services

- https://blog.postman.com/api-vs-web-service/#understanding-apis-vs-web-services

## Incremental Builds and caching by gradle

- https://docs.gradle.org/current/userguide/gradle_optimizations.html

- https://docs.gradle.org/current/userguide/build_cache.html

## Maven vs Gradle

- https://medium.com/@ahmettemelkundupoglu/maven-vs-gradle-a-detailed-comparison-of-pros-and-cons-with-examples-594ba33cc57f

## Ascii diagram

```mermaid
graph TD;
 Server --> ClientHandler;
 ClientHandler --> StreamReader;
 ClientHandler --> StreamWriter;
 ClientHandler --> XmlParser;
 ClientHandler --> RequestHandlers;
 ClientHandler --> PacketWriter;
 
 
 RequestHandlers --> ServiceCreator{implements Subscriber};
 RequestHandlers --> ClientChannel;
 RequestHandlers -->  BlockRequestHandler;
 RequestHandlers --> MessageRequestHandler;
 RequestHandlers --> IndicatorRequestHandler;
 RequestHandlers --> MessageAckRequestHandler;
 RequestHandlers --> PrivacyRequestHandler;
 RequestHandlers --> ProfileRequestHandler;
 RequestHandlers --> EntryOrExitRequestHandler;

 EntryOrExitRequestHandler --> ClientChannel;

```


