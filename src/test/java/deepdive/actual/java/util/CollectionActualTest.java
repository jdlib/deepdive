/*
 * Copyright (c) 2021 jdlib, https://github.com/jdlib
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package deepdive.actual.java.util;


import static deepdive.ExpectThat.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.Test;
import deepdive.actual.AbstractActualTest;


/**
 * Tests {@link CollectionActual}.
 */
public class CollectionActualTest extends AbstractActualTest
{
	@Test public void test()
	{
		// a mutable list, since we are also testing mutators of CollectionActual
		List<String> list = new ArrayList<>();
		Collections.addAll(list, "a", "b", "c");

		// testing CollectionActual methods
		// but using a ListActual to verify setter effect using ListActual.elems
		ListActual<String,?,?,?> a = expectThat(list)
			.not().empty()
			.contains("a")
			.size(3)
			.remove("c")
			.elems("a", "b")
			.remove("x", false)
			.add("d")
			.add("e", true)
			.elems("a", "b", "d", "e")
			.clear()
			.size(0);

			a.switchTo()
				.list().same(list);
			a.switchTo()
				.set().size(0);
			a.switchTo()
				.stream().count$(0);
			a.switchTo()
				.iterator().not().hasNext();
	}
}
