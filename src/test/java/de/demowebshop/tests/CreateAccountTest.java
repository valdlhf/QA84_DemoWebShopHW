
//12.08.2026 домашка
package de.demowebshop.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CreateAccountTest extends TestBase{


    @Test
    public void newUserRegisterPositiveTest(){
        /*
        1. прописали сначала вручную шаги
        //переход на регистрацию
        driver.findElement(By.cssSelector("[href='/register']")).click();
        // ввод данных:
        // фокус на поле
        driver.findElement(By.id("FirstName")).click();
        // отчистка поля на всякий случай
        driver.findElement(By.id("FirstName")).clear();
        // непосредственно ввод данных
        driver.findElement(By.id("FirstName")).sendKeys("Max");

         */
        // 2. сделали метод клик
        //выделили первую строку driver.findElement(By.cssSelector("[href='/register']")).click();
        // и нажали extract->method->переименовали на click->шестеренка->more options-> меняем на public->refactor->all
        // и ниже появился этот новый метод:
        //    public void click() {
        //        driver.findElement(By.cssSelector("[href='/register']")).click();
        //    }

        //3. в новом методе выделили By.cssSelector("[href='/register']")
        // и нажали extract->parameter->переименовали на locator->all
        // и теперь метод выглядит так:
        //    public void click(By locator) {
        //        driver.findElement(locator).click();
        //    }

// после третьего шага у нас выглядит так:
//        click(By.cssSelector("[href='/register']"));
//        click(By.id("FirstName"));
//        driver.findElement(By.id("FirstName")).clear();
//        driver.findElement(By.id("FirstName")).sendKeys("Max");

        // 4. из этих строк мы выделяем нижние три и делаем метод из них:
        //        click(By.id("FirstName"));
//        driver.findElement(By.id("FirstName")).clear();
//        driver.findElement(By.id("FirstName")).sendKeys("Max");
        // и нажали extract->method->переименовали на type->шестеренка->more options-> меняем на public->refactor->keep original signature
        // и ниже появился этот новый метод:
        //    public void type() {
        //        click(By.id("FirstName"));
        //        driver.findElement(By.id("FirstName")).clear();
        //        driver.findElement(By.id("FirstName")).sendKeys("Max");
        //    }

        //5. в новом методе выбираем By.id("FirstName") extract->parameter->replace all 3 occurrences->переименовали на input->all
        //теперь этот метод выглядит так:
        //    public void type(By input) {
        //        click(input);
        //        driver.findElement(input).clear();
        //        driver.findElement(input).sendKeys("Max");
        //    }

        //6. теперь делаем нараметр из стринга в посленей строчке:
        //выделяем "Max" extract->parameter->переименовали на text->all
        // тепрь метод выглядит так:
        //    public void type(By input, String text) {
        //        click(input);
        //        driver.findElement(input).clear();
        //        driver.findElement(input).sendKeys(text);
        //    }

        //7 переносим методы в TestBase
        //становимся внутри класса нет внутри метода а именно помле public class CreateAccountTest extends TestBase{->
        // Правый Клик->refactor->pull members up-> выбираем наши новые методы->refactor
        // и эти методв перенеслимь в TestBase сами

        // а это то что осталось от ихначально написанного
        click(By.cssSelector("[href='/register']"));
        type(By.id("FirstName"), "Max");

        //8. продоолжаю теперь заполнять другие поля с помощью методов новых:
//        type(By.id("LastName"),"Berg");
//        type(By.id("Email"),"maxb@gm.de");
//        type(By.id("Password"),"Asdfg12345!");
//        type(By.id("ConfirmPassword"),"Asdfg12345!");

        //9. создаем рандомность для имейла: прописали в тест базе новый метод newEmail()
        type(By.id("LastName"),"Berg");
        // и вместо почты ткт указали название метода newEmail()
        //        type(By.id("LastName"),"Berg");
        type(By.id("Email"),newEmail());
        type(By.id("Password"),"Asdfg12345!");
        type(By.id("ConfirmPassword"),"Asdfg12345!");


        //кликаем на кнопку регистрации
        click(By.id("register-button"));

        //проверка на то что мы заркгистрировались (заведома прописаил методы для этого в TestBase)
        Assert.assertTrue(isLogOutPresent());

    }

}
