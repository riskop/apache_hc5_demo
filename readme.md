
```
mvn clean install
cd target
java -jar demo-0.0.1-SNAPSHOT.jar
```

```
Caused by: org.apache.hc.core5.http.ConnectionClosedException: Premature end of chunk coded message body: closing chunk expected
        at org.apache.hc.core5.http.impl.io.ChunkedInputStream.getChunkSize(ChunkedInputStream.java:264)
        at org.apache.hc.core5.http.impl.io.ChunkedInputStream.nextChunk(ChunkedInputStream.java:223)
        at org.apache.hc.core5.http.impl.io.ChunkedInputStream.read(ChunkedInputStream.java:147)
        at org.apache.hc.core5.http.io.EofSensorInputStream.read(EofSensorInputStream.java:118)
        at java.base/java.util.zip.CheckedInputStream.read(CheckedInputStream.java:59)
        at java.base/java.util.zip.GZIPInputStream.readUByte(GZIPInputStream.java:277)
        at java.base/java.util.zip.GZIPInputStream.readUShort(GZIPInputStream.java:269)
        at java.base/java.util.zip.GZIPInputStream.readHeader(GZIPInputStream.java:175)
        at java.base/java.util.zip.GZIPInputStream.<init>(GZIPInputStream.java:79)
        at java.base/java.util.zip.GZIPInputStream.<init>(GZIPInputStream.java:91)
        at org.apache.hc.client5.http.entity.GZIPInputStreamFactory.create(GZIPInputStreamFactory.java:61)
        at org.apache.hc.client5.http.entity.LazyDecompressingInputStream.initWrapper(LazyDecompressingInputStream.java:54)
        at org.apache.hc.client5.http.entity.LazyDecompressingInputStream.read(LazyDecompressingInputStream.java:71)
        at java.base/sun.nio.cs.StreamDecoder.readBytes(StreamDecoder.java:329)
        at java.base/sun.nio.cs.StreamDecoder.implRead(StreamDecoder.java:372)
        at java.base/sun.nio.cs.StreamDecoder.lockedRead(StreamDecoder.java:215)
        at java.base/sun.nio.cs.StreamDecoder.read(StreamDecoder.java:169)
        at java.base/java.io.InputStreamReader.read(InputStreamReader.java:188)
        at java.base/java.io.Reader.read(Reader.java:265)
        at org.apache.hc.core5.http.io.entity.EntityUtils.toCharArrayBuffer(EntityUtils.java:188)
        at org.apache.hc.core5.http.io.entity.EntityUtils.toString(EntityUtils.java:231)
        at org.apache.hc.core5.http.io.entity.EntityUtils.toString(EntityUtils.java:371)
        at org.apache.hc.core5.http.io.entity.EntityUtils.toString(EntityUtils.java:351)
        at com.example.demo.Hc5PrematureEndOfChunkDemo.getNyugtaRossz(Hc5PrematureEndOfChunkDemo.java:57)
        at com.example.demo.Hc5PrematureEndOfChunkDemo.run(Hc5PrematureEndOfChunkDemo.java:51)
        at org.springframework.boot.SpringApplication.lambda$callRunner$5(SpringApplication.java:788)
        at org.springframework.util.function.ThrowingConsumer$1.acceptWithException(ThrowingConsumer.java:82)
        at org.springframework.util.function.ThrowingConsumer.accept(ThrowingConsumer.java:60)
        ... 22 common frames omitted
```