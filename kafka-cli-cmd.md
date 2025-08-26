Per

# 🐧 Kafka CLI Commands Cheat Sheet

---

## 🌱 Beginner (Daily Use)

👉 **Start Services**

```bash
zookeeper-server-start.sh config/zookeeper.properties      # Start Zookeeper
kafka-server-start.sh config/server.properties             # Start Kafka broker
```

👉 **Topic Operations**

```bash
kafka-topics.sh --create --topic my-topic --bootstrap-server localhost:9092 --partitions 1 --replication-factor 1   # Create topic
kafka-topics.sh --list --bootstrap-server localhost:9092                                                            # List topics
kafka-topics.sh --describe --topic my-topic --bootstrap-server localhost:9092                                       # Describe topic
kafka-topics.sh --delete --topic my-topic --bootstrap-server localhost:9092                                         # Delete topic
```

👉 **Produce & Consume**

```bash
kafka-console-producer.sh --topic my-topic --bootstrap-server localhost:9092         # Send messages
kafka-console-consumer.sh --topic my-topic --bootstrap-server localhost:9092         # Consume messages (live)
kafka-console-consumer.sh --topic my-topic --from-beginning --bootstrap-server localhost:9092  # Consume from beginning
```

---

## 🌿 Intermediate (Consumer Groups & Configs)

👉 **Consumer Groups**

```bash
kafka-consumer-groups.sh --bootstrap-server localhost:9092 --list                                # List groups
kafka-consumer-groups.sh --bootstrap-server localhost:9092 --describe --group my-group            # Group details (lag, offsets)
kafka-consumer-groups.sh --bootstrap-server localhost:9092 --group my-group --topic my-topic --reset-offsets --to-earliest --execute   # Reset offsets
```

👉 **Topic Config**

```bash
kafka-topics.sh --bootstrap-server localhost:9092 --alter --topic my-topic --partitions 3        # Increase partitions
kafka-configs.sh --bootstrap-server localhost:9092 --entity-type topics --entity-name my-topic --alter --add-config retention.ms=86400000   # Set retention
kafka-configs.sh --bootstrap-server localhost:9092 --entity-type topics --entity-name my-topic --describe   # Show topic configs
```

---

## 🌳 Advanced (Cluster, Monitoring, Security)

👉 **Cluster Info**

```bash
zookeeper-shell.sh localhost:2181 ls /brokers/ids                       # List broker IDs
kafka-metadata-quorum.sh --bootstrap-server localhost:9092 describe --status   # Cluster metadata (KRaft/ZK)
```

👉 **Monitoring & Debug**

```bash
kafka-consumer-groups.sh --bootstrap-server localhost:9092 --describe --group my-group   # Check consumer lag
kafka-dump-log.sh --files /tmp/kafka-logs/my-topic-0/00000000000000000000.log            # Inspect raw log
```

👉 **Security (SASL/ACLs)**

```bash
kafka-configs.sh --bootstrap-server localhost:9092 --entity-type users --entity-name alice --alter --add-config 'SCRAM-SHA-256=[password=secret]'   # Create user
kafka-acls.sh --bootstrap-server localhost:9092 --add --allow-principal User:alice --operation Read --topic my-topic   # Add ACL
```

---

# 🎯 Quick Memory Tags

* **🌱 Beginner** → Topics + Producer + Consumer
* **🌿 Intermediate** → Groups + Configs + Partitions
* **🌳 Advanced** → Cluster + Monitoring + Security

---

👉 Do you want me to make this into a **PDF Cheat Sheet (formatted, colorful)** so you can keep it offline for quick reference?
