### Крок 5

Створіть два класи, які реалізують інтерфейси `gnoolson.saturday_plugin_api.FunctionalityFactory` та `gnoolson.saturday_plugin_api.LuaModuleFactory`.

Ці фабрики повинні повертати екземпляри `Functionality` та `LuaModule`. Вони викликаються під час запуску сценарію.

Якщо для сценарію ввімкнене кешування, метод `getInstance(String scriptId, SafeLuaCallbackExecutor safeLuaCallbackExecutor)` класу `LuaModuleFactory` буде викликаний лише один раз - під час першого запуску сценарію.

`String scriptId` - Id конкретного сценарію.

`SafeLuaCallbackExecutor safeLuaCallbackExecutor` - для безпечного виконання функцій зворотного виклику (в іншому потоці).

```java
public class FunctionalityFactoryImpl implements FunctionalityFactory {

    private final MyCache cache;

    public FunctionalityFactoryImpl(MyCache cache) {
        this.cache = cache;
    }

    @Override
    public Functionality getInstance() {
        return cache;
    }

}

public class LuaModuleFactoryImpl implements LuaModuleFactory {

    @Override
    public LuaModule getInstance(String scriptId, SafeLuaCallbackExecutor safeLuaCallbackExecutor) {
        return new MyCacheLuaModule();
    }

}
```

---