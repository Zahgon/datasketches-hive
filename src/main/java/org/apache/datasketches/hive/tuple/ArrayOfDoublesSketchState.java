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

import org.apache.datasketches.tuple.arrayofdoubles.ArrayOfDoublesSketch;
import org.apache.datasketches.tuple.arrayofdoubles.ArrayOfDoublesUpdatableSketch;
import org.apache.datasketches.tuple.arrayofdoubles.ArrayOfDoublesUpdatableSketchBuilder;
import org.apache.hadoop.hive.serde2.objectinspector.PrimitiveObjectInspector;
import org.apache.hadoop.hive.serde2.objectinspector.primitive.PrimitiveObjectInspectorUtils;

class ArrayOfDoublesSketchState extends ArrayOfDoublesState {

    private ArrayOfDoublesUpdatableSketch sketch_;

    boolean isInitialized() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void init(final int nominalNumEntries, final float samplingProbability, final int numValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void update(final Object[] data, final PrimitiveObjectInspector keyInspector, final PrimitiveObjectInspector[] valuesInspectors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    ArrayOfDoublesSketch getResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
