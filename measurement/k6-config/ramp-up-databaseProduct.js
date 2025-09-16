import http from 'k6/http';
import {check} from 'k6';
import { Counter } from 'k6/metrics';
import { randomIntBetween, randomString } from 'https://jslib.k6.io/k6-utils/1.6.0/index.js';

const slowCounter = new Counter('slow_request_counter');

export const options = {
  discardResponseBodies: true,
  thresholds: {
    http_req_duration:    [{threshold:'p(95)<1000', abortOnFail: true}],
    slow_request_counter: [{threshold: 'count<10', abortOnFail: true}],
  },
  scenarios: {
    databaseProduct: {
      executor: 'ramping-arrival-rate',
      startRate: 8000,
      timeUnit: '1s',
      preAllocatedVUs: 4000,
      maxVUs: 50000,
      stages: [
        {target: 30000, duration: '2m'},
      ]
    },
  },
};

export default function () {
  const res = http.get(`http://192.168.0.183:8080/api/database-product/${randomIntBetween(1, 10000)}`)
  check(res, {
    'is status 200': (r) => r.status === 200,
    'duration more than 3s': (r) => r.timings.duration < 2000
  });
  if (res.timings.duration > 1000) {
    slowCounter.add(1);
  }
}
