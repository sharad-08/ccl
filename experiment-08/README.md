# Experiment 8 — Set Up a Single-Node Hadoop Cluster and Run WordCount

## 8.1 Aim

Install Hadoop on one computer, start HDFS and YARN, and count how many times each word appears in a text file.

## 8.2 Requirements

**Linux:** Ubuntu, Java 8, Hadoop 2.7.3, and SSH.

**Windows:** Windows 10, Java 8, Hadoop 2.8.0, and matching Windows binaries from the lab.

At least 4 GB RAM and 10 GB free disk space.

## 8.3 Theory

| Component | What it does |
|---|---|
| HDFS | The NameNode tracks file and block locations, and the DataNode stores blocks. |
| YARN | The ResourceManager allocates resources, and the NodeManager runs workloads. |
| MapReduce | Map emits `(word, 1)`, Shuffle groups identical words, and Reduce adds the counts. |

## 8.4 Procedure

1. **Set up Java and Hadoop.** Install Java 8, extract Hadoop, set `JAVA_HOME` and `HADOOP_HOME`, and add Hadoop’s `bin` and `sbin` directories to `PATH`. Check `java -version` and `hadoop version`.
2. **Configure Hadoop.** Under `etc/hadoop`, add the following properties inside each file’s `<configuration>` element.

   | File | Property | Value |
   |---|---|---|
   | `core-site.xml` | `fs.defaultFS` | `hdfs://localhost:9000` |
   | `hdfs-site.xml` | `dfs.replication` | `1` |
   | `mapred-site.xml` | `mapreduce.framework.name` | `yarn` |
   | `yarn-site.xml` | `yarn.nodemanager.aux-services` | `mapreduce_shuffle` |

3. **Set the Java path and storage options.** Set `JAVA_HOME` in `hadoop-env.sh` on Linux or `hadoop-env.cmd` on Windows. Set up passwordless SSH to localhost on Linux. For Windows storage paths and native binaries, see the [supplied lab manual](manual.txt).
4. **Start the cluster.** For a **new cluster only**, run `hdfs namenode -format`. On Linux, run `start-dfs.sh` and `start-yarn.sh`. On Windows, run `start-all.cmd` from `sbin`.
5. **Verify the services.** Run `jps` to check the NameNode, DataNode, ResourceManager, and NodeManager. In the Hadoop 2.x lab setup, open `http://localhost:50070` for HDFS and `http://localhost:8088` for YARN.
6. **Run WordCount.** Upload the sample file to HDFS, run the examples JAR, and display the reducer output.

   Run from this experiment folder on Ubuntu:

   ```bash
   hdfs dfs -mkdir -p /input_dir
   hdfs dfs -put sample.txt /input_dir/
   hdfs dfs -ls /input_dir
   hadoop jar "$HADOOP_HOME/share/hadoop/mapreduce/hadoop-mapreduce-examples-2.7.3.jar" \
     wordcount /input_dir /output_dir
   hdfs dfs -cat /output_dir/part-r-*
   ```

   On Windows, use the same HDFS paths and substitute the lab’s WordCount JAR. See [sample.txt](sample.txt) for the input.

## 8.5 Expected Output

```text
cloud       3
computing   1
hadoop      1
lab         2
```

## 8.6 Result

After completing the experiment, record your actual result. Example:

> Hadoop was configured as a single-node cluster. HDFS and YARN were started, and WordCount counted the words in the sample file.

## 8.7 Precautions

Format the NameNode only when creating a new cluster. Use a fresh output directory for each run. Check Hadoop’s `logs` folder if a service fails to start.
