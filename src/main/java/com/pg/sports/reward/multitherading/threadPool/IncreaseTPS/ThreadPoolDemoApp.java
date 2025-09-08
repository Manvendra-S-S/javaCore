package com.pg.sports.reward.multitherading.threadPool.IncreaseTPS;

public class ThreadPoolDemoApp {

//	@SpringBootApplication
//	@EnableAsync // Enables @Async support
//	public class ThreadPoolDemoApp {
//	    public static void main(String[] args) {
//	        SpringApplication.run(ThreadPoolDemoApp.class, args);
//	    }
//	}

//	@Configuration
//	public class ThreadPoolConfig {
//
//	    @Bean
//	    public ThreadPoolTaskExecutor taskExecutor() {
//	        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
//
//	        executor.setCorePoolSize(1);      // 1 thread executes tasks immediately
//	        executor.setMaxPoolSize(1);       // max 1 thread, will not scale beyond 1
//	        executor.setQueueCapacity(1);     // queue holds 1 task only
//	        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());
//	        // If the pool is busy and the queue is full, the caller thread executes the task immediately on main() thread,
//						slowing down the producer  Prevents RejectedExecutionException.
//	        executor.initialize();
//	        return executor;
//	    }
//	}
//
//	@Service
//	public class DemoService {
//	    @Async // This method will run asynchronously using ThreadPoolTaskExecutor
//	    public void processTask(int i) {
//	        System.out.println("Task " + i + " running on: " + Thread.currentThread().getName());
//	        try { Thread.sleep(2000); } catch (InterruptedException e) { }
//	        System.out.println("Task " + i + " completed on: " + Thread.currentThread().getName());
//	    }
//	}

//	@RestController
//	public class DemoController {
//
//	    @Autowired
//	    private DemoService demoService;
//
//	    @GetMapping("/start")
//	    public String startTasks() {
//	        for (int i = 1; i <= 5; i++) {
//	            demoService.processTask(i); 
//	            // This will submit 5 tasks:
//	            // Task 1 → executes on pool thread immediately
//	            // Task 2 → goes to queue
//	            // Task 3, 4, 5 → CallerRunsPolicy triggers → executed on main HTTP request thread sequentially, blocking the request until completed
//	        }
//	        return "Submitted 5 tasks";
//	    }
//	}

//	✅ Expected Behavior:
//		Task 1:
//		Executes immediately on executor thread (taskExecutor-1).
//		Task 2:
//		Queued, executes on executor thread after Task 1 finishes.
//		Task 3, 4, 5:
//		Queue full + max threads reached.
//		CallerRunsPolicy triggers:
//		Runs immediately on the calling thread (http-nio-8080-exec-1).
//		Blocks the HTTP request until these tasks complete sequentially.
//		The HTTP request will take ~6 seconds (3 tasks x 2 seconds) + time for queued tasks to finish.
	
}
