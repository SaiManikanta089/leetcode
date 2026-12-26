class Solution:
    def toggleLightBulbs(self, bulbs: list[int]) -> list[int]:
        list=[]
        for i in set(bulbs):
            if(bulbs.count(i)%2!=0):
                list.append(i)
            
        list.sort()
        return list
           