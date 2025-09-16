import http from 'k6/http';
import { check } from 'k6';
import { scenario } from 'k6/execution';

export const options = {
  discardResponseBodies: true,
  scenarios: {
    staticjson: {
      executor: 'constant-arrival-rate',
      timeUnit: '1s',
      duration: '30s',
      rate: 50000,
      preAllocatedVUs: 1000,
      maxVUs: 10000,
    },
  }
};

export default function () {
  const res = http.get(`http://192.168.0.183:8080/api/static-json`);
  check(res, { '200': r => r.status === 200 });
}
