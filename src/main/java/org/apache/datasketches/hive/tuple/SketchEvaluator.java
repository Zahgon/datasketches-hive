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

import java.util.Arrays;
import org.apache.datasketches.hive.common.BytesWritableHelper;
import org.apache.datasketches.tuple.Sketch;
import org.apache.datasketches.tuple.Sketches;
import org.apache.datasketches.tuple.Summary;
import org.apache.datasketches.tuple.SummaryDeserializer;
import org.apache.datasketches.tuple.SummaryFactory;
import org.apache.datasketches.tuple.SummarySetOperations;
import org.apache.hadoop.hive.ql.metadata.HiveException;
import org.apache.hadoop.hive.ql.udf.generic.GenericUDAFEvaluator;
import org.apache.hadoop.hive.serde2.objectinspector.PrimitiveObjectInspector;
import org.apache.hadoop.hive.serde2.objectinspector.StructObjectInspector;
import org.apache.hadoop.io.BytesWritable;
import org.apache.hadoop.io.IntWritable;

abstract class SketchEvaluator<S extends Summary> extends GenericUDAFEvaluator {

    protected static final String NOMINAL_NUM_ENTRIES_FIELD = "nominalEntries";

    protected static final String SKETCH_FIELD = "sketch";

    protected PrimitiveObjectInspector nominalNumEntriesInspector_;

    protected StructObjectInspector intermediateInspector_;

    /**
     * Get an instance of SummaryDeserializer
     * @return SummaryDeserializer
     */
    protected abstract SummaryDeserializer<S> getSummaryDeserializer();

    /**
     * Get an instance of SummaryFactory possibly parameterized
     * based on the original input array of objects.
     * Might be called once during the first call to iterate.
     * @param data original input array of objects
     * @return an instance of SummaryFactory
     */
    protected abstract SummaryFactory<S> getSummaryFactory(Object[] data);

    /**
     * Get an instance of SummarySetOperations possibly parameterized
     * based on the original input array of objects.
     * Might be called once during the first call to iterate.
     * @param data original input array of objects
     * @return an instance of SummarySetOperations
     */
    protected abstract SummarySetOperations<S> getSummarySetOperationsForIterate(Object[] data);

    @Override
    public Object terminatePartial(@SuppressWarnings("deprecation") final AggregationBuffer buf) throws HiveException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void merge(@SuppressWarnings("deprecation") final AggregationBuffer buf, final Object data) throws HiveException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void initializeState(final UnionState<S> state, final Object data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get an instance of SummarySetOperations possibly parameterized
     * based on the intermediate data object.
     * Might be called once during the first call to merge.
     * @param data intermediate data object
     * @return an instance of SummarySetOperations
     */
    protected abstract SummarySetOperations<S> getSummarySetOperationsForMerge(Object data);

    @Override
    public Object terminate(@SuppressWarnings("deprecation") final AggregationBuffer buf) throws HiveException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void reset(@SuppressWarnings("deprecation") final AggregationBuffer buf) throws HiveException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
