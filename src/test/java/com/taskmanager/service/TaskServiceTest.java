package com.taskmanager.service;

import com.taskmanager.dto.TaskRequest;
import com.taskmanager.dto.TaskResponse;
import com.taskmanager.entity.Task;
import com.taskmanager.entity.TaskPrioridade;
import com.taskmanager.entity.TaskStatus;
import com.taskmanager.exception.TaskNotFoundException;
import com.taskmanager.repository.TaskRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    private Task task;
    private TaskRequest taskRequest;

    @BeforeEach
    void setUp() {
        task = new Task();
        task.setId(1L);
        task.setTitulo("Tarefa de Teste");
        task.setDescricao("Descrição da tarefa de teste");
        task.setStatus(TaskStatus.PENDENTE);
        task.setPrioridade(TaskPrioridade.ALTA);
        task.setDataCriacao(LocalDateTime.now());
        task.setDataAtualizacao(LocalDateTime.now());

        taskRequest = new TaskRequest();
        taskRequest.setTitulo("Tarefa de Teste");
        taskRequest.setDescricao("Descrição da tarefa de teste");
        taskRequest.setStatus(TaskStatus.PENDENTE);
        taskRequest.setPrioridade(TaskPrioridade.ALTA);
    }

    @Test
    void createTask_ShouldReturnTaskResponse() {
        when(taskRepository.save(any(Task.class))).thenReturn(task);

        TaskResponse response = taskService.createTask(taskRequest);

        assertNotNull(response);
        assertEquals(task.getId(), response.getId());
        assertEquals(task.getTitulo(), response.getTitulo());
        assertEquals(task.getStatus(), response.getStatus());
        assertEquals(task.getPrioridade(), response.getPrioridade());
        verify(taskRepository, times(1)).save(any(Task.class));
    }

    @Test
    void getAllTasks_ShouldReturnListOfTasks() {
        Task task2 = new Task();
        task2.setId(2L);
        task2.setTitulo("Segunda Tarefa");
        task2.setStatus(TaskStatus.EM_ANDAMENTO);
        task2.setPrioridade(TaskPrioridade.MEDIA);

        when(taskRepository.findAll()).thenReturn(Arrays.asList(task, task2));

        List<TaskResponse> responses = taskService.getAllTasks();

        assertNotNull(responses);
        assertEquals(2, responses.size());
        verify(taskRepository, times(1)).findAll();
    }

    @Test
    void getTaskById_ShouldReturnTaskResponse_WhenTaskExists() {
        when(taskRepository.findById(1L)).thenReturn(Optional.of(task));

        TaskResponse response = taskService.getTaskById(1L);

        assertNotNull(response);
        assertEquals(task.getId(), response.getId());
        assertEquals(task.getTitulo(), response.getTitulo());
        verify(taskRepository, times(1)).findById(1L);
    }

    @Test
    void getTaskById_ShouldThrowException_WhenTaskNotFound() {
        when(taskRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(TaskNotFoundException.class, () -> taskService.getTaskById(999L));
        verify(taskRepository, times(1)).findById(999L);
    }

    @Test
    void updateTask_ShouldReturnUpdatedTask_WhenTaskExists() {
        TaskRequest updateRequest = new TaskRequest();
        updateRequest.setTitulo("Tarefa Atualizada");
        updateRequest.setDescricao("Descrição atualizada");
        updateRequest.setStatus(TaskStatus.CONCLUIDA);
        updateRequest.setPrioridade(TaskPrioridade.BAIXA);

        when(taskRepository.findById(1L)).thenReturn(Optional.of(task));
        when(taskRepository.save(any(Task.class))).thenReturn(task);

        TaskResponse response = taskService.updateTask(1L, updateRequest);

        assertNotNull(response);
        verify(taskRepository, times(1)).findById(1L);
        verify(taskRepository, times(1)).save(any(Task.class));
    }

    @Test
    void updateTask_ShouldThrowException_WhenTaskNotFound() {
        when(taskRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(TaskNotFoundException.class, () -> taskService.updateTask(999L, taskRequest));
        verify(taskRepository, times(1)).findById(999L);
        verify(taskRepository, never()).save(any(Task.class));
    }

    @Test
    void deleteTask_ShouldDeleteTask_WhenTaskExists() {
        when(taskRepository.existsById(1L)).thenReturn(true);
        doNothing().when(taskRepository).deleteById(1L);

        taskService.deleteTask(1L);

        verify(taskRepository, times(1)).existsById(1L);
        verify(taskRepository, times(1)).deleteById(1L);
    }

    @Test
    void deleteTask_ShouldThrowException_WhenTaskNotFound() {
        when(taskRepository.existsById(999L)).thenReturn(false);

        assertThrows(TaskNotFoundException.class, () -> taskService.deleteTask(999L));
        verify(taskRepository, times(1)).existsById(999L);
        verify(taskRepository, never()).deleteById(999L);
    }

    @Test
    void getTasksByStatus_ShouldReturnFilteredTasks() {
        when(taskRepository.findByStatusOrderByDataCriacaoDesc(TaskStatus.PENDENTE))
                .thenReturn(Arrays.asList(task));

        List<TaskResponse> responses = taskService.getTasksByStatus(TaskStatus.PENDENTE);

        assertNotNull(responses);
        assertEquals(1, responses.size());
        assertEquals(TaskStatus.PENDENTE, responses.get(0).getStatus());
        verify(taskRepository, times(1)).findByStatusOrderByDataCriacaoDesc(TaskStatus.PENDENTE);
    }

    @Test
    void getTasksByPrioridade_ShouldReturnFilteredTasks() {
        when(taskRepository.findByPrioridadeOrderByDataCriacaoDesc(TaskPrioridade.ALTA))
                .thenReturn(Arrays.asList(task));

        List<TaskResponse> responses = taskService.getTasksByPrioridade(TaskPrioridade.ALTA);

        assertNotNull(responses);
        assertEquals(1, responses.size());
        assertEquals(TaskPrioridade.ALTA, responses.get(0).getPrioridade());
        verify(taskRepository, times(1)).findByPrioridadeOrderByDataCriacaoDesc(TaskPrioridade.ALTA);
    }
}

