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
package org.apache.datasketches.hive.theta;

import org.apache.datasketches.memory.Memory;
import org.apache.datasketches.theta.SetOperation;
import org.apache.datasketches.theta.Sketch;
import org.apache.datasketches.theta.Union;
import org.apache.hadoop.hive.ql.udf.generic.GenericUDAFEvaluator.AbstractAggregationBuffer;
import org.apache.hadoop.hive.serde2.objectinspector.PrimitiveObjectInspector;
import org.apache.hadoop.hive.serde2.objectinspector.primitive.PrimitiveObjectInspectorUtils;

class UnionState extends AbstractAggregationBuffer {

    static final float DEFAULT_SAMPLING_PROBABILITY = 1;

    private int nominalEntries_;

    private long seed_;

    private Union union_;

    public boolean isInitialized() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // sampling probability is not relevant for merging
    public void init(final int nominalEntries, final long seed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void init(final int nominalEntries, final float samplingProbability, final long seed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNominalEntries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getSeed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void update(final Memory mem) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void update(final Object value, final PrimitiveObjectInspector objectInspector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Sketch getResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
