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
package org.apache.datasketches.hive.quantiles;

import java.util.Comparator;
import org.apache.datasketches.common.ArrayOfItemsSerDe;
import org.apache.datasketches.memory.Memory;
import org.apache.datasketches.quantiles.ItemsSketch;
import org.apache.datasketches.quantiles.ItemsUnion;
import org.apache.hadoop.hive.ql.udf.generic.GenericUDAFEvaluator.AbstractAggregationBuffer;

class ItemsUnionState<T> extends AbstractAggregationBuffer {

    private final Class<T> clazz_;

    private final Comparator<? super T> comparator_;

    private final ArrayOfItemsSerDe<T> serDe_;

    private ItemsUnion<T> union;

    ItemsUnionState(final Class<T> clazz, final Comparator<? super T> comparator, final ArrayOfItemsSerDe<T> serDe) {
        this.clazz_ = clazz;
        this.comparator_ = comparator;
        this.serDe_ = serDe;
    }

    // initializing is needed only in the first phase (iterate)
    void init(final int k) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean isInitialized() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void update(final T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void update(final Memory serializedSketch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ItemsSketch<T> getResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
