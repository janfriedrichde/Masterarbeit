import http from 'k6/http';
import { check } from 'k6';
import { scenario } from 'k6/execution';
import { randomIntBetween, randomString } from 'https://jslib.k6.io/k6-utils/1.6.0/index.js';

export const options = {
  discardResponseBodies: true,
  scenarios: {
    cpucalc: {
      executor: 'constant-arrival-rate',
      timeUnit: '1s',
      duration: '30s',
      rate: 10,
      preAllocatedVUs: 100,
      maxVUs: 10000,
    },
  }
};

export default function () {
  const res = http.get(`http://192.168.0.183:8080/api/cpu-calculation/${randomString(10)}`);
  check(res, { '200': r => r.status === 200 });
}
