import threading
import time

lock = False
item = None

def test_and_set():
    global lock
    old = lock
    lock = True
    return old

def release_lock():
    global lock
    lock = False

def producer():
    global item
    for i in range(5):

        while test_and_set():
            pass

        item = i
        print("Produced:", item)

        release_lock()
 

def consumer():
    global item
    for i in range(5):

        while test_and_set():
            pass

        print("Consumed:", item)

        release_lock()
    

p = threading.Thread(target=producer)
c = threading.Thread(target=consumer)

p.start()
c.start()

p.join()
c.join()