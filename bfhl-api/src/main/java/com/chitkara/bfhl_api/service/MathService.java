package com.chitkara.bfhl_api.service;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class MathService {

    public List<Integer> fibonacci(int n) {
        List<Integer> res = new ArrayList<>();
        int a = 0, b = 1;
        for (int i = 0; i < n; i++) {
            res.add(a);
            int c = a + b;
            a = b;
            b = c;
        }
        return res;
    }

    public List<Integer> filterPrimes(List<Integer> arr) {
        List<Integer> res = new ArrayList<>();
        for (int x : arr) {
            if (isPrime(x)) res.add(x);
        }
        return res;
    }

    private boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public int lcm(List<Integer> arr) {
        int ans = arr.get(0);
        for (int i = 1; i < arr.size(); i++) {
            ans = ans * arr.get(i) / gcd(ans, arr.get(i));
        }
        return ans;
    }

    public int hcf(List<Integer> arr) {
        int ans = arr.get(0);
        for (int i = 1; i < arr.size(); i++) {
            ans = gcd(ans, arr.get(i));
        }
        return ans;
    }

    private int gcd(int a, int b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }
}

