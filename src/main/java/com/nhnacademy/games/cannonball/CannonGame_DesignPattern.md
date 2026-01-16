# DesignPattern in CannonGame 


## GameLoop
- GameLoop is the Strategy context and delegates before/after frame behavior to FrameCallbacks.
- It owns the fixed update loop and invokes the injected strategy each frame.
