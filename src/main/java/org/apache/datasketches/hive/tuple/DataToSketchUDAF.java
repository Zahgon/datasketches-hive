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

import static org.apache.datasketches.thetacommon.ThetaUtil.DEFAULT_NOMINAL_ENTRIES;
import java.util.Arrays;
import org.apache.datasketches.tuple.UpdatableSummary;
import org.apache.hadoop.hive.ql.exec.UDFArgumentException;
import org.apache.hadoop.hive.ql.exec.UDFArgumentTypeException;
import org.apache.hadoop.hive.ql.metadata.HiveException;
import org.apache.hadoop.hive.ql.parse.SemanticException;
import org.apache.hadoop.hive.ql.udf.generic.AbstractGenericUDAFResolver;
import org.apache.hadoop.hive.ql.udf.generic.GenericUDAFEvaluator;
import org.apache.hadoop.hive.ql.udf.generic.GenericUDAFParameterInfo;
import org.apache.hadoop.hive.serde2.objectinspector.ObjectInspector;
import org.apache.hadoop.hive.serde2.objectinspector.ObjectInspectorFactory;
import org.apache.hadoop.hive.serde2.objectinspector.PrimitiveObjectInspector;
import org.apache.hadoop.hive.serde2.objectinspector.PrimitiveObjectInspector.PrimitiveCategory;
import org.apache.hadoop.hive.serde2.objectinspector.StructObjectInspector;
import org.apache.hadoop.hive.serde2.objectinspector.primitive.PrimitiveObjectInspectorFactory;
import org.apache.hadoop.hive.serde2.objectinspector.primitive.PrimitiveObjectInspectorUtils;

/**
 * <p><b>Note</b> Strings as raw data values are encoded as a UTF-16 VARCHAR
 * prior to being submitted to the sketch. If the user requires a different
 * encoding for cross-platform compatibility, it is recommended that these values be encoded prior
 * to being submitted and then typed as a BINARY byte[].</p>
 */
@SuppressWarnings("deprecation")
public abstract class DataToSketchUDAF extends AbstractGenericUDAFResolver {

    @Override
    public GenericUDAFEvaluator getEvaluator(final GenericUDAFParameterInfo info) throws SemanticException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Override this if your UDF has more arguments
     * @param inspectors array of inspectors
     * @throws SemanticException if anything is wrong
     */
    protected void checkExtraArguments(final ObjectInspector[] inspectors) throws SemanticException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * This is needed because a concrete UDAF is going to have its own concrete evaluator static inner class.
     * @return an instance of evaluator
     */
    public abstract GenericUDAFEvaluator createEvaluator();

    public static abstract class DataToSketchEvaluator<U, S extends UpdatableSummary<U>> extends SketchEvaluator<S> {

        private static final float DEFAULT_SAMPLING_PROBABILITY = 1f;

        private PrimitiveObjectInspector keyInspector_;

        private PrimitiveObjectInspector valueInspector_;

        private PrimitiveObjectInspector samplingProbabilityInspector_;

        private Mode mode_;

        @Override
        public ObjectInspector init(final Mode mode, final ObjectInspector[] inspectors) throws HiveException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void iterate(final AggregationBuffer buf, final Object[] data) throws HiveException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void initializeState(final SketchState<U, S> state, final Object[] data) {
            int nominalNumEntries = DEFAULT_NOMINAL_ENTRIES;
            if (this.nominalNumEntriesInspector_ != null) {
                nominalNumEntries = PrimitiveObjectInspectorUtils.getInt(data[2], this.nominalNumEntriesInspector_);
            }
            float samplingProbability = DEFAULT_SAMPLING_PROBABILITY;
            if (this.samplingProbabilityInspector_ != null) {
                samplingProbability = PrimitiveObjectInspectorUtils.getFloat(data[3], this.samplingProbabilityInspector_);
            }
            state.init(nominalNumEntries, samplingProbability, getSummaryFactory(data));
        }

        @Override
        public AggregationBuffer getNewAggregationBuffer() throws HiveException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Override this if it takes more than a cast to convert Hive value into the sketch update type U
         * @param data Hive value object
         * @param valueInspector PrimitiveObjectInspector for the value
         * @return extracted value
         * @throws HiveException if anything goes wrong
         */
        public U extractValue(final Object data, final PrimitiveObjectInspector valueInspector) throws HiveException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
