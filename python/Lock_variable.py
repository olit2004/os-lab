import threading

lock=0
item=None

def producer ():
    global lock,item
    for i in range (5):
        while (lock==1):
            pass
        lock=1
        item=i
        print("produced ",item)
        lock=0

def consumer ():
    global lock ,item 
    for i in range (5):
        while (lock==1):
            pass

        lock=1
        print("consumed ",item)
        lock=0  


p= threading.Thread(target=producer)
c= threading.Thread(target=consumer)

p.start()
c.start()

p.join()
c.join()

