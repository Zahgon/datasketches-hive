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

import static org.apache.datasketches.thetacommon.ThetaUtil.DEFAULT_UPDATE_SEED;
import java.util.Arrays;
import org.apache.datasketches.hive.common.BytesWritableHelper;
import org.apache.datasketches.memory.Memory;
import org.apache.datasketches.theta.Intersection;
import org.apache.datasketches.theta.SetOperation;
import org.apache.datasketches.theta.Sketch;
import org.apache.datasketches.theta.Sketches;
import org.apache.hadoop.hive.ql.exec.Description;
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
import org.apache.hadoop.hive.serde2.objectinspector.StandardStructObjectInspector;
import org.apache.hadoop.hive.serde2.objectinspector.StructObjectInspector;
import org.apache.hadoop.hive.serde2.objectinspector.primitive.PrimitiveObjectInspectorFactory;
import org.apache.hadoop.hive.serde2.objectinspector.primitive.PrimitiveObjectInspectorUtils;
import org.apache.hadoop.io.BytesWritable;
import org.apache.hadoop.io.LongWritable;

@Description(name = "intersectSketch", value = "_FUNC_(sketch, seed) - Compute the intersection of sketches", extended = "Example:\n" + "> SELECT intersectSketch(sketch) FROM src;\n" + "The return value is a binary blob that contains a compact sketch, which can " + "be operated on by the other sketch-related functions. " + "The seed is optional, " + "and using it is not recommended unless you really know why you need it.")
@SuppressWarnings("deprecation")
public class IntersectSketchUDAF extends AbstractGenericUDAFResolver {

    @Override
    public GenericUDAFEvaluator getEvaluator(final GenericUDAFParameterInfo info) throws SemanticException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static class IntersectSketchUDAFEvaluator extends GenericUDAFEvaluator {

        protected static final String SEED_FIELD = "seed";

        protected static final String SKETCH_FIELD = "sketch";

        // FOR PARTIAL1 and COMPLETE modes: ObjectInspectors for original data
        private transient PrimitiveObjectInspector inputObjectInspector;

        protected transient PrimitiveObjectInspector seedObjectInspector;

        // FOR PARTIAL2 and FINAL modes: ObjectInspectors for partial aggregations
        protected transient StructObjectInspector intermediateObjectInspector;

        @Override
        public ObjectInspector init(final Mode mode, final ObjectInspector[] parameters) throws HiveException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void iterate(final AggregationBuffer buf, final Object[] data) throws HiveException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object terminatePartial(final AggregationBuffer buf) throws HiveException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void merge(final AggregationBuffer buf, final Object data) throws HiveException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object terminate(final AggregationBuffer buf) throws HiveException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public AggregationBuffer getNewAggregationBuffer() throws HiveException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void reset(final AggregationBuffer buf) throws HiveException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static class IntersectionState extends AbstractAggregationBuffer {

            private long seed_;

            private Intersection intersection_;

            boolean isInitialized() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            void init(final long seed) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            long getSeed() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            void update(final Memory serializedSketch) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            Sketch getResult() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            void reset() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
    }
}
