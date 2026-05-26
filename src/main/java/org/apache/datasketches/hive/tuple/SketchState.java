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

import org.apache.datasketches.tuple.Sketch;
import org.apache.datasketches.tuple.SummaryFactory;
import org.apache.datasketches.tuple.UpdatableSketch;
import org.apache.datasketches.tuple.UpdatableSketchBuilder;
import org.apache.datasketches.tuple.UpdatableSummary;
import org.apache.hadoop.hive.serde2.objectinspector.PrimitiveObjectInspector;
import org.apache.hadoop.hive.serde2.objectinspector.primitive.PrimitiveObjectInspectorUtils;

class SketchState<U, S extends UpdatableSummary<U>> extends State<S> {

    private UpdatableSketch<U, S> sketch_;

    boolean isInitialized() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void init(final int nominalNumEntries, final float samplingProbability, final SummaryFactory<S> summaryFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void update(final Object data, final PrimitiveObjectInspector keyObjectInspector, final U value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    Sketch<S> getResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
