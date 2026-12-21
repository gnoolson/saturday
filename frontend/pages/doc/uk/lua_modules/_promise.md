<h1 class="pt-5" id="promise">Promise</h1>

Клас `Promise` представляє результат асинхронної операції (успішний або з помилкою) і дозволяє зручно його обробити. Він особливо корисний для тривалих операцій: замість блокування виконання сценарію ви можете задати колбек, який запуститься лише тоді, коли результат буде готовий.

Екземпляр цього класу створюється лише на боці Java (Luaj). У самих Lua-сценаріях можна тільки отримати готовий екземпляр.

Пам'ятайте, що один і той самий сценарій (екземпляр sandbox) виконується виключно в однопотоковому режимі.


## Приклад

```lua
local promise = HttpClient.asyncSend(...)

promise:andThen(function(result)
    -- обробка успішного результату
end, function(err)
    -- обробка помилки
end)

-- або так
local promise2 = HttpClient.asyncSend(...)

promise2 = promise2:andThen(function(result)
    -- обробка успішного результату
end)

promise2 = promise2:catch(function(err)
    -- обробка помилки
end)

local state = promise2:getState() -- "pending" | "fulfilled" | "rejected"
local result = promise2:getResult() -- result | err | nil
```

---
