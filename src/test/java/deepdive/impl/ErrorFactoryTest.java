/*
 * Copyright (c) 2026 jdlib, https://github.com/jdlib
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
package deepdive.impl;


import static deepdive.ExpectStatic.*;
import static deepdive.ExpectThat.*;
import java.util.List;
import org.junit.Test;


public class ErrorFactoryTest
{
	@Test
	public void testJunit4() throws Exception
	{
		ErrorFactory factory = new ErrorFactory.JUnit4();
		expectEqual("JUnit4", factory.toString());

		AssertionError error1 = factory.create("err1", null, true, "a", "b");
		expectThat(error1).message("err1 expected:<[a]> but was:<[b]>");

		AssertionError error2 = factory.create("err2", null, false, null, null);
		expectThat(error2).message("err2");

		expectThat(factory.createMulti("x", List.of(error1, error2)))
			.isA(AssertionError.class).message().contains("err1").contains("err2");
	}
}
