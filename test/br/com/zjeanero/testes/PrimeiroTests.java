package br.com.zjeanero.testes;

import org.junit.Assert;
import org.junit.Test;

public class PrimeiroTests {

    @Test
    public void test() {
        String nome = "Jean";
        Assert.assertEquals("Jean", nome);
    }

    @Test
    public void testNotEquals() {
        String nome = "Jean";
        Assert.assertNotEquals("Jean1", nome);
    }
}