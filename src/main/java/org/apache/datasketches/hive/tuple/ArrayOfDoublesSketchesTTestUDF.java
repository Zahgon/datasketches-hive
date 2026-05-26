/*
 * Licensed to the Apache Software Foundation (ASF) under one
 * or more contributor license agreements.  See the NOTICE file
 * distributed with this work for additional information
 * regarding copyright ownership.  The ASF licenses this file
 * to you under the Apache License, Version 2.0 (the
 * "License"); you may not use this file except in compliance
 * with the License.  You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an
 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied.  See the License for the
 * specific language governing permissions and limitations
 * under the License.
 */
package org.apache.datasketches.hive.tuple;

import java.util.ArrayList;
import java.util.List;
import org.apache.commons.math3.stat.descriptive.SummaryStatistics;
import org.apache.commons.math3.stat.inference.TTest;
import org.apache.datasketches.hive.common.BytesWritableHelper;
import org.apache.datasketches.tuple.arrayofdoubles.ArrayOfDoublesSketch;
import org.apache.datasketches.tuple.arrayofdoubles.ArrayOfDoublesSketches;
import org.apache.hadoop.hive.ql.exec.Description;
import org.apache.hadoop.hive.ql.exec.UDF;
import org.apache.hadoop.io.BytesWritable;

@Description(name = "ArrayOfDoublesSketchesTTest", value = "_FUNC_(sketchA, sketchB)", extended = "Performs t-test and returns a list of p-values given two ArrayOfDoublesSketches." + " The result will be N double values, where N is the number of double values kept in the" + " sketch per key. The resulting p-values are probabilities that differences in means are" + " due to chance")
@SuppressWarnings("deprecation")
public class ArrayOfDoublesSketchesTTestUDF extends UDF {

    /**
     * T-test on a given pair of ArrayOfDoublesSketches
     * @param serializedSketchA ArrayOfDoublesSketch in as serialized binary
     * @param serializedSketchB ArrayOfDoublesSketch in as serialized binary
     * @return list of p-values
     */
    public List<Double> evaluate(final BytesWritable serializedSketchA, final BytesWritable serializedSketchB) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
