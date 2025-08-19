package com.vidhi.spark.beginner;

import org.apache.spark.SparkConf;
import org.apache.spark.api.java.JavaPairRDD;
import org.apache.spark.api.java.JavaRDD;
import org.apache.spark.api.java.JavaSparkContext;
import scala.Tuple2;

import java.util.Arrays;

public class CharCount {
    public static void main(String[] args) {

        SparkConf conf = new SparkConf().setAppName("FilteredKeywordApp")
                .setMaster("local[*]");

        JavaSparkContext sc = new JavaSparkContext(conf);

        JavaRDD<String> lines = sc.textFile("C:\\Users\\vidhi\\eclipse-workspace\\spark-assigment\\src\\main\\resources\\input.txt");

        JavaRDD<String> chars = lines.flatMap(line-> Arrays.asList(line.split("")).iterator());

        JavaPairRDD<String,Integer> counts = chars
                .mapToPair(ch->new Tuple2<>(ch,1))
                .reduceByKey(Integer::sum);

        counts.collect().forEach(System.out::println);

        sc.close();



    }

    // lines ->["Hello spark", "Hello World", "Apache spark in Java"]

    //flatmap -> "Hello spark" → ["H","e","l","l","o"," ","s","p","a","r","k"]
                  //"Hello World" → ["H","e","l","l","o"," ","W","o","r","l","d"]

    //combined rdd : "H","e","l","l","o"," ","s","p","a","r","k", "H","e","l","l","o"," ","W","o","r","l","d"]

    //Map to (char, 1) : ("H",1), ("e",1), ("l",1), ("l",1), ("o",1), ...

    //: ReduceByKey (sum counts per character) : "H" → 2  , "e" → 3,  "o" → 4 , "l" → 5

}
