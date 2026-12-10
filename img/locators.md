

 https://the-internet.herokuapp.com/
 https://www.epam.com/

| # | Web Element                    | Locator Type                | Locator                | Description |
|---|--------------------------------|-----------------------------|------------------------|---|
| 1 | ![img_1.png](img_1.png)        | ID                          | example-filter-box |поиск+фильтр элементов |
| 2 | [img.png](img.png)             |  Name                       | q                  | |
| 3 | ![img_2.png](img_2.png)        | ClassName                   | cloudservices servicecomponents                 | |
| 4 | button ![img_3.png](img_3.png) | TagName                     |    button            | |
| 5 | ![img_4.png](img_4.png)        | LinkText                    |By.linkText("Hungary (English)")|Hungary location link |
| 6 | [img_5.png](img_5.png)         | PartialLinkText             |By.partialLinkText("Hungary")|Hungary location link |
| 7 | Hungary location link          | CSS Selector                |a.mobile-location-selector__link| |
|   |                                |                             |a[href='https://careers.epam.hu']|             |
| 8 | ![img_7.png](img_7.png)        | Relative XPath              | By.xpath("//a[@href='/careers']");                  | |
| 9 | ![img_8.png](img_8.png)        | XPath Functions / Operators | By.xpath("//a[contains(@class,'top-navigation') and contains(text(),'Career')]");                | |
| 10 | ![img_9.png](img_9.png)        | XPath Axes                  | By.xpath("//a[@href='/careers']/parent::li");                  | |
//li[@class='top-navigation__item epam']/span/a[@href='/careers']