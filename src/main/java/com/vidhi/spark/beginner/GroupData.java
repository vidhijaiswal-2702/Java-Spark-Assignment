// 7. Implement a Java Spark job to group data by a column and count rows per group
package com.vidhi.spark.beginner;

import org.apache.spark.sql.Dataset;
import org.apache.spark.sql.Row;
import org.apache.spark.sql.SparkSession;

public class GroupData {
public static void main(String[] args){
    SparkSession spark = SparkSession.builder()
            .appName("GroupDataApp")
            .master("local[*]")
            .getOrCreate();

    Dataset<Row> df = spark.read().json("C:\\Users\\vidhi\\eclipse-workspace\\spark-assigment\\src\\main\\resources\\dept.json");

    df.groupBy("dept_name").count().show();

    spark.close();


}
}
