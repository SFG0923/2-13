import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import org.example.*;

class TaxDeclarationTest {

    @Test
    void testTaxCalculationFromExample() {
        double[] source1 = new double[12];
        source1[0] = 1200.00;
        source1[1] = 2300.00;
        source1[2] = 24000.00;
        source1[3] = 25000.00;
        double[] source2 = new double[12];
        source2[1] = 50.00;
        IncomeCertificate cert1 = new IncomeCertificate(2020, "Иванов И.И.", "Организация 1", source1);
        IncomeCertificate cert2 = new IncomeCertificate(2020, "Иванов И.И.", "Организация 2", source2);

        TaxDeclaration declaration = new TaxDeclaration(2020, "Иванов И.И.", cert1, cert2);
        assertEquals(1200.0, declaration.getMonthlyIncomes()[0]);
        assertEquals(2350.0, declaration.getMonthlyIncomes()[1]);
        assertEquals(27550.0, declaration.getCumulativeIncomes()[2], 0.01);
        assertEquals(461.50, declaration.getCumulativeTaxes()[2], 0.01);
        assertEquals(3711.50, declaration.getCumulativeTaxes()[3], 0.01);
    }

    @Test
    void testHighIncomeBracket() {
        double[] incomes = new double[12];
        incomes[0] = 300000.0;

        IncomeCertificate cert = new IncomeCertificate(2020, "Богач", "Банк", incomes);
        TaxDeclaration dec = new TaxDeclaration(2020, "Богач", cert);
        assertEquals(40080.0, dec.getTotalAnnualTax(), 0.01);
    }
}