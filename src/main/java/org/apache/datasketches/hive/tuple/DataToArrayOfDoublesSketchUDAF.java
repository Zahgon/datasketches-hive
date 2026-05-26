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
import org.apache.hadoop.hive.ql.exec.Description;
import org.apache.hadoop.hive.ql.exec.UDFArgumentException;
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

@Description(name = "DataToArrayOfDoublesSketch", value = "_FUNC_(key, double param 1, ..., double param N, nominal number of entries, sampling probability)", extended = "Returns an ArrayOfDoublesSketch as a binary blob that can be operated on by other" + " ArrayOfDoublesSketch related functions. " + "The nominal number of entries is optional, must be a power of 2," + " and controls the relative error expected from the sketch." + " A number of 16384 can be expected to yield errors of roughly +-1.5% in the estimation of" + " uniques. The default number is defined in the sketches-core library, and at the time of this" + " writing was 4096 (about 3% error)." + " The sampling probability is optional and must be from 0 to 1. The default is 1 (no sampling)")
@SuppressWarnings("deprecation")
public class DataToArrayOfDoublesSketchUDAF extends AbstractGenericUDAFResolver {

    @Override
    public GenericUDAFEvaluator getEvaluator(final GenericUDAFParameterInfo info) throws SemanticException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class DataToArrayOfDoublesSketchEvaluator extends ArrayOfDoublesSketchEvaluator {

        private static final float DEFAULT_SAMPLING_PROBABILITY = 1f;

        private PrimitiveObjectInspector keyInspector_;

        private PrimitiveObjectInspector[] valuesInspectors_;

        private PrimitiveObjectInspector samplingProbabilityInspector_;

        private int numValues_;

        private Mode mode_;

        @Override
        public ObjectInspector init(final Mode mode, final ObjectInspector[] parameters) throws HiveException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void iterate(final AggregationBuffer buf, final Object[] data) throws HiveException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void initializeState(final ArrayOfDoublesSketchState state, final Object[] data) {
            int nominalNumEntries = DEFAULT_NOMINAL_ENTRIES;
            if (this.nominalNumEntriesInspector_ != null) {
                nominalNumEntries = PrimitiveObjectInspectorUtils.getInt(data[this.numValues_ + 1], this.nominalNumEntriesInspector_);
            }
            float samplingProbability = DEFAULT_SAMPLING_PROBABILITY;
            if (this.samplingProbabilityInspector_ != null) {
                samplingProbability = PrimitiveObjectInspectorUtils.getFloat(data[this.numValues_ + 2], this.samplingProbabilityInspector_);
            }
            state.init(nominalNumEntries, samplingProbability, this.numValues_);
        }

        @Override
        public AggregationBuffer getNewAggregationBuffer() throws HiveException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
