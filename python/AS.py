import threading


turn = 0
item = None

def producer():
    global turn, item
    for i in range(5):
        while turn != 0:
            pass

        item = i
        print("Produced:", item)
        turn = 1


def consumer():
    global turn, item
    for i in range(5):
        while turn != 1:
            pass

        print("Consumed:", item)
        turn = 0
 

p = threading.Thread(target=producer)
c = threading.Thread(target=consumer)

p.start()
c.start()

p.join()
c.join()