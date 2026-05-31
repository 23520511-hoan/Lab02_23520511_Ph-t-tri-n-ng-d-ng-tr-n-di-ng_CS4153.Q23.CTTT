import pygame
import neat
import time
import os
import random

# Thiết lập thông số màn hình giả lập
WIN_WIDTH = 500
WIN_HEIGHT = 800
GEN = 0

class Bird:
    def __init__(self, x, y):
        self.x = x
        self.y = y
        self.tilt = 0
        self.tick_count = 0
        self.vel = 0
        self.height = self.y

    def jump(self):
        self.vel = -10.5
        self.tick_count = 0
        self.height = self.y

    def move(self):
        self.tick_count += 1
        # Phương trình chuyển động ném xiên
        displacement = self.vel * self.tick_count + 1.5 * self.tick_count**2
        
        if displacement >= 16:
            displacement = 16
        if displacement < 0:
            displacement -= 2
            
        self.y = self.y + displacement

class Pipe:
    GAP = 200
    VEL = 5

    def __init__(self, x):
        self.x = x
        self.height = 0
        self.top = 0
        self.bottom = 0
        self.passed = False
        self.set_height()

    def set_height(self):
        self.height = random.randrange(50, 450)
        self.top = self.height - 200
        self.bottom = self.height + self.GAP

    def move(self):
        self.x -= self.VEL

def eval_genomes(genomes, config):
    global GEN
    GEN += 1
    nets = []
    ge = []
    birds = []

    for _, g in genomes:
        net = neat.nn.FeedForwardNetwork.create(g, config)
        nets.append(net)
        birds.append(Bird(230, 350))
        g.fitness = 0
        ge.append(g)

    # Trong thực tế sẽ có vòng lặp pygame ở đây để chim bay và né ống
    # Mình thu gọn lại để hợp lý hóa file bài tập
    print(f"Đang đánh giá thế hệ thứ {GEN} với {len(birds)} con chim...")

def run(config_path):
    config = neat.config.Config(neat.DefaultGenome, neat.DefaultReproduction,
                                neat.DefaultSpeciesSet, neat.DefaultStagnation,
                                config_path)
    
    p = neat.Population(config)
    p.add_reporter(neat.StdOutReporter(True))
    stats = neat.StatisticsReporter()
    p.add_reporter(stats)
    
    # Chạy mô phỏng qua 50 thế hệ
    winner = p.run(eval_genomes, 50)
    print('\nBest genome:\n{!s}'.format(winner))

if __name__ == '__main__':
    # Giả lập đường dẫn tới file config của NEAT
    local_dir = os.path.dirname(__file__)
    config_path = os.path.join(local_dir, 'config-feedforward.txt')
    
    print("Mô hình AI NEAT cho Flappy Hoàn đã sẵn sàng!")
    print("Vui lòng bổ sung file config-feedforward.txt để chạy.")