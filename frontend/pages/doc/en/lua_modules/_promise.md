<h1 class="pt-5" id="promise">Promise</h1>

The `Promise` class represents the result of an asynchronous operation (either fulfilled or failed) and provides a convenient way to handle it. It is especially useful for long-running operations: instead of blocking execution, you can register a callback that runs only when the result is ready.

Instances of this class can only be created on the Java (Luaj) side. Lua scripts can only receive an existing instance.

Keep in mind that each script runs in single-threaded mode.


## Example

```lua
local promise = HttpClient.asyncSend(...)

promise:andThen(function(result)
    -- handle successful result
end, function(err)
    -- handle error
end)

-- or like this
local promise2 = HttpClient.asyncSend(...)

promise2 = promise2:andThen(function(result)
    -- handle successful result
end)

promise2 = promise2:catch(function(err)
    -- handle error
end)

local state = promise2:getState() -- "pending" | "fulfilled" | "rejected"
local result = promise2:getResult() -- result | err | nil
```

---
