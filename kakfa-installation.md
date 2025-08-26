
# 🖥️ Kafka 3.9.1 Local Installation Guide

## 1️⃣ Prerequisites

* **Java**: Kafka 3.9.1 requires **Java 11+**
* 
  👉 Check with:
  ```bash
  java -version
  ```
* **Download Kafka**: [Kafka 3.9.1 binaries](https://kafka.apache.org/downloads)

---

## 2️⃣ Download & Extract

1. Go to [Apache Kafka Downloads](https://kafka.apache.org/downloads)
   Choose **Kafka 3.9.1 – Scala 2.13**
   (Binary tar/zip file).

2. Extract it:

   ```bash
   tar -xzf kafka_2.13-3.9.1.tgz
   cd kafka_2.13-3.9.1
   ```
   *(On Windows, unzip instead).*

---

## 3️⃣ Start Zookeeper (needed for Kafka < 4.x)

Kafka 3.9.1 still needs **Zookeeper**.

Run:

```bash
bin/zookeeper-server-start.sh config/zookeeper.properties
```

👉 Windows (PowerShell/CMD):

```bat
.\bin\windows\zookeeper-server-start.bat .\config\zookeeper.properties
```

---

## 4️⃣ Start Kafka Broker

Open **another terminal** and run:

```bash
bin/kafka-server-start.sh config/server.properties
```

👉 Windows:

```bat
.\bin\windows\kafka-server-start.bat .\config\server.properties
```

---

## 5️⃣ Create a Topic

```bash
bin/kafka-topics.sh --create --topic test-topic --bootstrap-server localhost:9092
```

👉 Windows:

```bat
.\bin\windows\kafka-topics.bat --create --topic test-topic --bootstrap-server localhost:9092
```

---

## 6️⃣ Produce Messages

```bash
bin/kafka-console-producer.sh --topic test-topic --bootstrap-server localhost:9092
```

👉 Windows:

```bat
.\bin\windows\kafka-console-producer.bat --topic test-topic --bootstrap-server localhost:9092
```

👉 Type some text, hit **Enter** – it will be published.

---

## 7️⃣ Consume Messages

```bash
bin/kafka-console-consumer.sh --topic test-topic --from-beginning --bootstrap-server localhost:9092
```

👉 Windows:

```bat
.\bin\windows\kafka-console-consumer.bat --topic test-topic --from-beginning --bootstrap-server localhost:9092
```

You’ll see the producer messages appear here 🎉

---

## 8️⃣ Stop Kafka & Zookeeper

* Press **CTRL+C** in terminals to stop.
* Or kill processes manually.

---

✅ Now Kafka 3.9.1 is installed & running locally.


