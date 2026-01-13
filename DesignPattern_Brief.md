# Brief Design Pattern

## Strategy
- The variable behavior (before/after frame work) is provided via a parameter.
- The loop keeps a fixed structure and calls the injected behavior each frame.
- This allows swapping behavior without subclassing the loop.
- GameLoop uses FrameCallbacks as the injected strategy for per-frame actions.

## Template Method
- The loop defines the skeleton of the frame update flow.
- Custom behavior is inserted at defined hook points.
- This keeps control flow centralized while allowing extension.

## GameLoop
- GameLoop is the Strategy context and delegates before/after frame behavior to FrameCallbacks.
- It owns the fixed update loop and invokes the injected strategy each frame.
