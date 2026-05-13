package com.workintech.s17d2.tax;

import org.springframework.stereotype.Component;

@Component
//component anatosyonu kullaninca tek bir instance olusturulur ondan dolayi POJO larda kullanmadik
//tek bir vergi sinifi oldugu icin boyle birden fazla developer olabilir ama vergi bir tanedir
//Bu yapıda Spring, DeveloperTax'ten bir tane üretir ve her ihtiyacın olduğunda sana o hazır nesneyi verir.
public class DeveloperTax implements Taxable{
    @Override
    public double getSimpleTaxRate(){
        return 15.0;
    }

    @Override
    public double getMiddleTaxRate() {
        return 25.0;
    }

    @Override
    public double getUpperTaxRate() {
        return 35.0;
    }
}
