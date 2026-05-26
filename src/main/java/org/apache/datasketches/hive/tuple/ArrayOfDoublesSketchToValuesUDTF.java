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
import java.util.Arrays;
import java.util.List;
import org.apache.datasketches.hive.common.BytesWritableHelper;
import org.apache.datasketches.tuple.arrayofdoubles.ArrayOfDoublesSketch;
import org.apache.datasketches.tuple.arrayofdoubles.ArrayOfDoublesSketchIterator;
import org.apache.datasketches.tuple.arrayofdoubles.ArrayOfDoublesSketches;
import org.apache.hadoop.hive.ql.exec.Description;
import org.apache.hadoop.hive.ql.exec.UDFArgumentException;
import org.apache.hadoop.hive.ql.exec.UDFArgumentTypeException;
import org.apache.hadoop.hive.ql.metadata.HiveException;
import org.apache.hadoop.hive.ql.udf.generic.GenericUDTF;
import org.apache.hadoop.hive.serde2.objectinspector.ObjectInspector;
import org.apache.hadoop.hive.serde2.objectinspector.ObjectInspectorFactory;
import org.apache.hadoop.hive.serde2.objectinspector.PrimitiveObjectInspector;
import org.apache.hadoop.hive.serde2.objectinspector.StructObjectInspector;
import org.apache.hadoop.hive.serde2.objectinspector.primitive.PrimitiveObjectInspectorFactory;
import org.apache.hadoop.io.BytesWritable;

@Description(name = "ArrayOfDoublesSketchToValues", value = "_FUNC_(sketch) Return the list of tuple values", extended = "Returns associated values of a given ArrayOfDoublesSketch as rows." + " Each row will be N double values, where N is the number of double values kept in the" + " sketch per key.")
public class ArrayOfDoublesSketchToValuesUDTF extends GenericUDTF {

    PrimitiveObjectInspector inputObjectInspector;

    @Override
    public StructObjectInspector initialize(final ObjectInspector[] inspectors) throws UDFArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void process(final Object[] data) throws HiveException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() throws HiveException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static List<Double> primitivesToList(final double[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
