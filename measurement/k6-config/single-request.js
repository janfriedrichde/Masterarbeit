import http from 'k6/http';
import { randomIntBetween, randomString } from 'https://jslib.k6.io/k6-utils/1.6.0/index.js';


export const options = {
    discardResponseBodies: true,
    iterations: 1,
    vus: 1
    //duration: '10s'
}

export default function () {
    const baseUrl = 'http://192.168.0.183:8080/api/'
    http.get(baseUrl+'static-json')
}

