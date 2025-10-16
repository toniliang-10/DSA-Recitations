#!/bin/bash
# Compile and run Location.java with proper classpath
javac -cp Bag.jar.test Location.java
java -cp .:Bag.jar.test Location
