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
import org.apache.datasketches.memory.Memory;
import org.apache.datasketches.tuple.Sketches;
import org.apache.datasketches.tuple.Summary;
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

/**
 * Generic implementation to be sub-classed with a particular type of Summary
 */
@SuppressWarnings("deprecation")
public abstract class UnionSketchUDAF extends AbstractGenericUDAFResolver {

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

    public static abstract class UnionSketchEvaluator<S extends Summary> extends SketchEvaluator<S> {

        private PrimitiveObjectInspector sketchInspector_;

        @Override
        public ObjectInspector init(final Mode mode, final ObjectInspector[] inspectors) throws HiveException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void iterate(final AggregationBuffer buf, final Object[] data) throws HiveException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected void initializeState(final UnionState<S> state, final Object[] data) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public AggregationBuffer getNewAggregationBuffer() throws HiveException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
