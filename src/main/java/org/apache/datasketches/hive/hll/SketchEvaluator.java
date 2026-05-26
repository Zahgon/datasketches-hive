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
package org.apache.datasketches.hive.hll;

import java.util.Arrays;
import org.apache.datasketches.hive.common.BytesWritableHelper;
import org.apache.datasketches.hll.HllSketch;
import org.apache.datasketches.hll.TgtHllType;
import org.apache.hadoop.hive.ql.metadata.HiveException;
import org.apache.hadoop.hive.ql.udf.generic.GenericUDAFEvaluator;
import org.apache.hadoop.hive.serde2.objectinspector.PrimitiveObjectInspector;
import org.apache.hadoop.hive.serde2.objectinspector.StructObjectInspector;
import org.apache.hadoop.io.BytesWritable;
import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.Text;

// This class implements functionality common to DataToSketch and UnionSketch
abstract class SketchEvaluator extends GenericUDAFEvaluator {

    static final int DEFAULT_LG_K = 12;

    static final TgtHllType DEFAULT_HLL_TYPE = TgtHllType.HLL_4;

    protected static final String LG_K_FIELD = "lgK";

    protected static final String HLL_TYPE_FIELD = "type";

    protected static final String SKETCH_FIELD = "sketch";

    protected PrimitiveObjectInspector inputInspector_;

    protected PrimitiveObjectInspector lgKInspector_;

    protected PrimitiveObjectInspector hllTypeInspector_;

    protected StructObjectInspector intermediateInspector_;

    @Override
    public Object terminatePartial(@SuppressWarnings("deprecation") final AggregationBuffer buf) throws HiveException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void merge(@SuppressWarnings("deprecation") final AggregationBuffer buf, final Object data) throws HiveException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void initializeState(final UnionState state, final Object data) {
        final int lgK = ((IntWritable) this.intermediateInspector_.getStructFieldData(data, this.intermediateInspector_.getStructFieldRef(LG_K_FIELD))).get();
        final TgtHllType type = TgtHllType.valueOf(((Text) this.intermediateInspector_.getStructFieldData(data, this.intermediateInspector_.getStructFieldRef(HLL_TYPE_FIELD))).toString());
        state.init(lgK, type);
    }

    @Override
    public Object terminate(@SuppressWarnings("deprecation") final AggregationBuffer buf) throws HiveException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void reset(@SuppressWarnings("deprecation") final AggregationBuffer buf) throws HiveException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
