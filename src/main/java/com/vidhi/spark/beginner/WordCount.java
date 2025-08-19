//1. Create a Spark application in Java to count words in a text file.

package com.vidhi.spark.beginner;

import org.apache.spark.SparkConf;
import org.apache.spark.api.java.JavaPairRDD;
import org.apache.spark.api.java.JavaRDD;
import org.apache.spark.api.java.JavaSparkContext;
import scala.Tuple2;

import java.util.Arrays;

public class WordCount {
    public static void main(String[] args){
        SparkConf conf = new SparkConf().setAppName("WordCountApp")
                .setMaster("local[*]");

        JavaSparkContext sc = new JavaSparkContext(conf);
          //lines -> list like structure
         JavaRDD<String> lines = sc.textFile("C:\\Users\\vidhi\\eclipse-workspace\\spark-assigment\\src\\main\\resources\\input.txt");

         JavaRDD<String> words = lines.flatMap(line-> Arrays.asList(line.split(" ")).iterator());

        JavaPairRDD<String,Integer> wordPairs = words.mapToPair(word->new Tuple2<>(word,1));
        //[("hello", 1), ("world", 1), ("hello", 1), ("Spark", 1)]

        JavaPairRDD<String,Integer> wordCounts = wordPairs.reduceByKey((a,b)->a+b);
        //reduceByKey() = group by word and add their counts.

        wordCounts.foreach(result->System.out.println(result._1()+":" +result._2()));

        try {
            Thread.sleep(1000000000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }


        sc.close();







    }

}
