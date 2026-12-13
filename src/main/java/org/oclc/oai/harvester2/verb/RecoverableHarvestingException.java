
/*
 *
 *  Copyright 2006 OCLC, Online Computer Library Center
 *  Licensed under the Apache License, Version 2.0 (the "License");
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *
 *  http://www.apache.org/licenses/LICENSE-2.0
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS,
 *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *  See the License for the specific language governing permissions and
 *  limitations under the License.
 *
 *  Thi file was modified to be part of LA Referencia software platform LRHarvester v4.x and
 *  is redistributed respecting the original licence.
 *
 *  For any further information please contact
 *  Lautaro Matas <lmatas@gmail.com>
 *
 */
package org.oclc.oai.harvester2.verb;

public class RecoverableHarvestingException extends Exception {
    private long retryAfterMillis = -1;

    /** A nonnegative delay comes from the repository's Retry-After header. */
    public RecoverableHarvestingException(String message, long retryAfterMillis) {
        super(message);
        this.retryAfterMillis = retryAfterMillis;
    }

    public long getRetryAfterMillis() { return retryAfterMillis; }


	public RecoverableHarvestingException() {
		// TODO Auto-generated constructor stub
	}

	public RecoverableHarvestingException(String arg0) {
		super(arg0);
		// TODO Auto-generated constructor stub
	}

	public RecoverableHarvestingException(Throwable arg0) {
		super(arg0);
		// TODO Auto-generated constructor stub
	}

	public RecoverableHarvestingException(String arg0, Throwable arg1) {
		super(arg0, arg1);
		// TODO Auto-generated constructor stub
	}

	public RecoverableHarvestingException(String arg0, Throwable arg1, boolean arg2, boolean arg3) {
		super(arg0, arg1, arg2, arg3);
		// TODO Auto-generated constructor stub
	}

}
